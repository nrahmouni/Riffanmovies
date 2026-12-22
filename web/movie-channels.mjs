// Metadata only. The operator sets one authorized HTTPS endpoint. Network
// destinations are never taken from channel rows, click actions or API replies.
import {lookup} from 'node:dns/promises';
import https from 'node:https';
import {isIP} from 'node:net';
import {setTimeout as delay} from 'node:timers/promises';
import {isPublicIp} from './media-proxy.mjs';

const list=v=>Array.isArray(v)?v:[];
const text=v=>typeof v==='string'||typeof v==='number'?String(v).trim().slice(0,4096):'';
const id=v=>/^[1-9]\d{0,18}$/.test(text(v))?text(v):'';
const maxBytes=8*1024*1024;

function art(value){
  try{
    const u=new URL(text(value));
    if(u.protocol==='https:'&&!u.port&&!u.username&&!u.password&&!u.search&&!u.hash&&
       !isIP(u.hostname)&&!u.hostname.startsWith('[')&&u.hostname.includes('.')&&
       !/\.(local|localhost|internal)\.?$/i.test(u.hostname)) return u.href;
  }catch{}
  return '';
}

// Keep the card data separate from user/session fields and playback links.
function card(row,channel,banner){
  if(!row||typeof row!=='object')return;
  const key=id(row.id)||id(row.videoId)||id(row.vod_id);
  const title=text(row.vod_name)||text(row.name);
  if(!key||!title)return;
  const seasons=list(row.series_info).filter(s=>id(s?.vod_id)&&text(s.series))
    .map(s=>({vod_id:id(s.vod_id),series:text(s.series),default:s.default===true}));
  const episodes=list(row.vod_collection).filter(e=>e&&e.is_ad!==true&&Number(e.is_ad)!==1&&text(e.title))
    .map(e=>({vod_id:id(e.vod_id),title:text(e.title),episodeNum:id(e.episodeNum)}));
  const series=seasons.length>0||Number(row.vod_total)>1||episodes.length>1||
    /\b(series?|tv|televisi[oó]n)\b/i.test([channel,text(row.videoType),text(row.moduleName)].join(' '));
  const item={id:key,title,kind:series?'series':'movie',poster:art(row.vod_pic)||art(row.coverUrl),
    backdrop:art(banner),series_info:seasons,vod_collection:episodes};
  for(const field of ['vod_year','vod_tag','tag','vod_blurb','videoDesc','simpleDesc','vod_actor',
    'actor','vod_director','director','vod_area','area','vod_douban_score','audio_language_tag',
    'vod_total','vod_serial','vod_isend','vod_is_update'])item[field]=text(row[field]);
  return item;
}

function combine(items,item){
  const current=items.get(item.id);
  if(!current){items.set(item.id,item);return;}
  if(item.kind==='series')current.kind='series';
  for(const [key,value] of Object.entries(item)){
    if(Array.isArray(value)?value.length>current[key].length:!current[key])current[key]=value;
  }
}

// Resolve once per refresh and pin that public address for every channel.
// Keep the original hostname for HTTPS certificate verification.
async function transport(endpoint,signal){
  const addresses=await lookup(endpoint.hostname,{family:4,all:true});
  if(!addresses.length||addresses.some(a=>!isPublicIp(a.address)))throw Error('NONPUBLIC_ADDRESS');
  const pinned=addresses[0];
  return (url,options)=>new Promise((resolve,reject)=>{
    signal.throwIfAborted();
    const req=https.request(url,{method:'POST',agent:false,signal:options.signal,
      headers:Object.fromEntries(options.headers),family:4,
      lookup:(_host,opts,done)=>opts.all?done(null,[pinned]):done(null,pinned.address,4)
    },res=>{
      const status=res.statusCode;
      if(status!==200){res.destroy();resolve({status});return;}
      resolve({status,body:res});
    });
    req.on('error',reject);
    req.end(options.body);
  });
}

export async function fetchChannels({url,headers,body,pages,fetcher}){
  const endpoint=new URL(url);
  if(endpoint.protocol!=='https:'||endpoint.username||endpoint.password||endpoint.port||
    endpoint.search||endpoint.hash||endpoint.pathname!=='/api/channel/get_list'||
    isIP(endpoint.hostname)||endpoint.hostname.startsWith('[')||!endpoint.hostname.includes('.')||
    /\.(local|localhost|internal)\.?$/i.test(endpoint.hostname))throw Error('CHANNEL_URL');
  const deadline=AbortSignal.timeout(25000);
  const send=fetcher??await transport(endpoint,deadline);
  headers.set('content-type','application/x-www-form-urlencoded');
  headers.set('accept-encoding','identity');
  let budget=32*1024*1024, calls=0;
  async function post(target,form){
    for(let attempt=0;;attempt++){
      deadline.throwIfAborted();
      if(++calls>80)throw Error('CHANNEL_LIMIT');
      const signal=AbortSignal.any([deadline,AbortSignal.timeout(8000)]);
      const response=await send(target,{method:'POST',headers,body:form.toString(),redirect:'error',signal});
      if([401,403].includes(response.status))throw Error('AUTHORIZATION');
      if(!attempt&&[502,503,504].includes(response.status)){
        await delay(350,undefined,{signal:deadline});continue;
      }
      if(response.status!==200||!response.body)throw Error('UPSTREAM_HTTP_'+response.status);
      const parts=[];let size=0;
      for await(const part of response.body){
        size+=part.length;budget-=part.length;
        if(size>maxBytes||budget<0)throw Error('CHANNEL_SIZE');
        parts.push(part);
      }
      const data=JSON.parse(Buffer.concat(parts).toString('utf8'));
      if([401,403].includes(Number(data?.code)))throw Error('AUTHORIZATION');
      // Movie V3 BaseResponse.isOk() in classes7.dex checks code == 10000.
      if(data?.code==null)throw Error('CHANNEL_FORMAT');
      if(data.code!==10000 && data.code!=='10000')throw Error('CHANNEL_STATUS');
      if(!Array.isArray(data?.result))throw Error('CHANNEL_FORMAT');
      return data.result;
    }
  }
  const channels=new Map();
  for(const row of await post(endpoint,new URLSearchParams(body))){
    if(id(row?.id)&&text(row.channel_name))channels.set(id(row.id),text(row.channel_name));
  }
  if(channels.size>48)throw Error('CHANNEL_LIMIT');
  const info=new URL('/api/channel/get_info',endpoint);
  const items=new Map();
  for(const [channel_id,name] of channels){
    const seen=new Set();
    for(let page=1;page<=pages;page++){
      const rows=await post(info,new URLSearchParams({channel_id,psize:'100',pn:String(page)}));
      if(rows.length&&!rows.some(row=>Array.isArray(row?.block_list)))throw Error('CHANNEL_FORMAT');
      const before=seen.size;
      for(const module of rows){
        for(const block of list(module?.block_list)){
          if(!block)continue;
          for(const row of [block.vod_info,...list(block.vod_list)]){
            const item=card(row,name,row===block.vod_info?block.banner_pic:'');
            if(!item)continue;
            combine(items,item);seen.add(item.id);
            if(items.size>20000)throw Error('CHANNEL_LIMIT');
          }
        }
      }
      if(seen.size===before)break;
    }
  }
  return [...items.values()];
}
