package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ImmutableRangeSet<C extends Comparable> extends f<C> implements Serializable {
    public static final ImmutableRangeSet<Comparable<?>> c = new ImmutableRangeSet<>(ImmutableList.of());
    public static final ImmutableRangeSet<Comparable<?>> d = new ImmutableRangeSet<>(ImmutableList.of((Object) Range.all()));
    public final transient ImmutableList<Range<C>> a;
    public transient ImmutableRangeSet<C> b;

    public final class AsSet extends ImmutableSortedSet<C> {
        public transient Integer c;
        private final DiscreteDomain<C> domain;

        public class a extends AbstractIterator<C> {
            public final Iterator<Range<C>> c;
            public Iterator<C> d = Iterators.g();

            public a() {
                this.c = ImmutableRangeSet.this.a.iterator();
            }

            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public C a() {
                while (!this.d.hasNext()) {
                    if (!this.c.hasNext()) {
                        return (C) b();
                    }
                    this.d = ContiguousSet.create(this.c.next(), AsSet.this.domain).iterator();
                }
                return this.d.next();
            }
        }

        public class b extends AbstractIterator<C> {
            public final Iterator<Range<C>> c;
            public Iterator<C> d = Iterators.g();

            public b() {
                this.c = ImmutableRangeSet.this.a.reverse().iterator();
            }

            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public C a() {
                while (!this.d.hasNext()) {
                    if (!this.c.hasNext()) {
                        return (C) b();
                    }
                    this.d = ContiguousSet.create(this.c.next(), AsSet.this.domain).descendingIterator();
                }
                return this.d.next();
            }
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        public AsSet(DiscreteDomain<C> discreteDomain) {
            super(Ordering.natural());
            this.domain = discreteDomain;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        public ImmutableSortedSet<C> createDescendingSet() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // java.util.NavigableSet
        public r2<C> descendingIterator() {
            return new b();
        }

        public ImmutableSortedSet<C> headSetImpl(C c, boolean z) {
            return subSet(Range.upTo(c, BoundType.forBoolean(z)));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableRangeSet.this.a.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public r2<C> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.c;
            if (numValueOf == null) {
                long size = 0;
                r2 it = ImmutableRangeSet.this.a.iterator();
                while (it.hasNext()) {
                    size += (long) ContiguousSet.create((Range) it.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(Ints.m(size));
                this.c = numValueOf;
            }
            return numValueOf.intValue();
        }

        public ImmutableSortedSet<C> subSet(Range<C> range) {
            return ImmutableRangeSet.this.m17subRangeSet((Range) range).asSet(this.domain);
        }

        public ImmutableSortedSet<C> subSetImpl(C c, boolean z, C c2, boolean z2) {
            return (z || z2 || Range.compareOrThrow(c, c2) != 0) ? subSet(Range.range(c, BoundType.forBoolean(z), c2, BoundType.forBoolean(z2))) : ImmutableSortedSet.of();
        }

        public ImmutableSortedSet<C> tailSetImpl(C c, boolean z) {
            return subSet(Range.downTo(c, BoundType.forBoolean(z)));
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.a.toString();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.a, this.domain);
        }

        public int indexOf(Object obj) {
            if (contains(obj)) {
                Objects.requireNonNull(obj);
                Comparable comparable = (Comparable) obj;
                long size = 0;
                r2 it = ImmutableRangeSet.this.a.iterator();
                while (it.hasNext()) {
                    Range range = (Range) it.next();
                    if (range.contains(comparable)) {
                        return Ints.m(size + ((long) ContiguousSet.create(range, this.domain).indexOf(comparable)));
                    }
                    size += (long) ContiguousSet.create(range, this.domain).size();
                }
                throw new AssertionError("impossible");
            }
            return -1;
        }
    }

    public static class AsSetSerializedForm<C extends Comparable> implements Serializable {
        private final DiscreteDomain<C> domain;
        private final ImmutableList<Range<C>> ranges;

        public Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }

        public AsSetSerializedForm(ImmutableList<Range<C>> immutableList, DiscreteDomain<C> discreteDomain) {
            this.ranges = immutableList;
            this.domain = discreteDomain;
        }
    }

    public final class ComplementRanges extends ImmutableList<Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public ComplementRanges() {
            boolean zHasLowerBound = ((Range) ImmutableRangeSet.this.a.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            boolean zHasUpperBound = ((Range) y1.f(ImmutableRangeSet.this.a)).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = ImmutableRangeSet.this.a.size() - 1;
            size = zHasLowerBound ? size + 1 : size;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        @Override // java.util.List
        public Range<C> get(int i) {
            Cut cutBelowAll;
            k5.l.k(i, this.size);
            if (this.positiveBoundedBelow) {
                cutBelowAll = i == 0 ? Cut.belowAll() : ((Range) ImmutableRangeSet.this.a.get(i - 1)).upperBound;
            } else {
                cutBelowAll = ((Range) ImmutableRangeSet.this.a.get(i)).upperBound;
            }
            return Range.create(cutBelowAll, (this.positiveBoundedAbove && i == this.size + (-1)) ? Cut.aboveAll() : ((Range) ImmutableRangeSet.this.a.get(i + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private final ImmutableList<Range<C>> ranges;

        public Object readResolve() {
            if (this.ranges.isEmpty()) {
                return ImmutableRangeSet.of();
            }
            return this.ranges.equals(ImmutableList.of((Object) Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.ranges);
        }

        public SerializedForm(ImmutableList<Range<C>> immutableList) {
            this.ranges = immutableList;
        }
    }

    public static class a<C extends Comparable<?>> {
        public final List<Range<C>> a = Lists.i();

        public ImmutableRangeSet<C> c() {
            ImmutableList.a aVar = new ImmutableList.a(this.a.size());
            Collections.sort(this.a, Range.rangeLexOrdering());
            g2 g2VarQ = Iterators.q(this.a.iterator());
            while (g2VarQ.hasNext()) {
                Range rangeSpan = (Range) g2VarQ.next();
                while (g2VarQ.hasNext()) {
                    Range range = (Range) g2VarQ.peek();
                    if (!rangeSpan.isConnected(range)) {
                        break;
                    }
                    k5.l.j(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                    rangeSpan = rangeSpan.span((Range) g2VarQ.next());
                }
                aVar.i(rangeSpan);
            }
            ImmutableList immutableListM = aVar.m();
            if (immutableListM.isEmpty()) {
                return ImmutableRangeSet.of();
            }
            return (immutableListM.size() == 1 && ((Range) y1.i(immutableListM)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet<>(immutableListM);
        }

        public a<C> d(a<C> aVar) {
            b(aVar.a);
            return this;
        }

        public a<C> a(Range<C> range) {
            k5.l.i(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.a.add(range);
            return this;
        }

        public a<C> b(Iterable<Range<C>> iterable) {
            Iterator<Range<C>> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this.a = immutableList;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(i2<C> i2Var) {
        k5.l.m(i2Var);
        if (i2Var.isEmpty()) {
            return of();
        }
        if (i2Var.encloses(Range.all())) {
            return all();
        }
        if (i2Var instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) i2Var;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf((Collection) i2Var.asRanges()));
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of() {
        return c;
    }

    @Deprecated
    public void addAll(i2<C> i2Var) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ boolean enclosesAll(i2 i2Var) {
        return super.enclosesAll(i2Var);
    }

    @Deprecated
    public void removeAll(i2<C> i2Var) {
        throw new UnsupportedOperationException();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> all() {
        return d;
    }

    public static <C extends Comparable<?>> a<C> builder() {
        return new a<>();
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of(Range<C> range) {
        k5.l.m(range);
        if (range.isEmpty()) {
            return of();
        }
        return range.equals(Range.all()) ? all() : new ImmutableRangeSet<>(ImmutableList.of((Object) range));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public final ImmutableList<Range<C>> a(final Range<C> range) {
        if (this.a.isEmpty() || range.isEmpty()) {
            return ImmutableList.of();
        }
        if (range.encloses(span())) {
            return this.a;
        }
        final int iB = range.hasLowerBound() ? SortedLists.b(this.a, Range.upperBoundFn(), range.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        final int iB2 = (range.hasUpperBound() ? SortedLists.b(this.a, Range.lowerBoundFn(), range.upperBound, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : this.a.size()) - iB;
        return iB2 == 0 ? ImmutableList.of() : (ImmutableList<Range<C>>) new ImmutableList<Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.List
            public Range<C> get(int i) {
                k5.l.k(i, iB2);
                return (i == 0 || i == iB2 + (-1)) ? ((Range) ImmutableRangeSet.this.a.get(i + iB)).intersection(range) : (Range) ImmutableRangeSet.this.a.get(i + iB);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return iB2;
            }

            @Override // com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        };
    }

    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: from bridge method before code generation */
    public ImmutableSet<Range<C>> m14asDescendingSetOfRanges() {
        return this.a.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.a.reverse(), Range.rangeLexOrdering().reverse());
    }

    /* JADX INFO: renamed from: asRanges, reason: from bridge method before code generation */
    public ImmutableSet<Range<C>> m15asRanges() {
        return this.a.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.a, Range.rangeLexOrdering());
    }

    /* JADX INFO: renamed from: complement, reason: from bridge method before code generation */
    public ImmutableRangeSet<C> m16complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.b;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.a.isEmpty()) {
            ImmutableRangeSet<C> immutableRangeSetAll = all();
            this.b = immutableRangeSetAll;
            return immutableRangeSetAll;
        }
        if (this.a.size() == 1 && ((Range) this.a.get(0)).equals(Range.all())) {
            ImmutableRangeSet<C> immutableRangeSetOf = of();
            this.b = immutableRangeSetOf;
            return immutableRangeSetOf;
        }
        ImmutableRangeSet<C> immutableRangeSet2 = new ImmutableRangeSet<>(new ComplementRanges(), this);
        this.b = immutableRangeSet2;
        return immutableRangeSet2;
    }

    public boolean encloses(Range<C> range) {
        int iC = SortedLists.c(this.a, Range.lowerBoundFn(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return iC != -1 && ((Range) this.a.get(iC)).encloses(range);
    }

    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    public boolean intersects(Range<C> range) {
        int iC = SortedLists.c(this.a, Range.lowerBoundFn(), range.lowerBound, Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if (iC < this.a.size() && ((Range) this.a.get(iC)).isConnected(range) && !((Range) this.a.get(iC)).intersection(range).isEmpty()) {
            return true;
        }
        if (iC > 0) {
            int i = iC - 1;
            if (((Range) this.a.get(i)).isConnected(range) && !((Range) this.a.get(i)).intersection(range).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public boolean isPartialView() {
        return this.a.isPartialView();
    }

    public Range<C> rangeContaining(C c2) {
        int iC = SortedLists.c(this.a, Range.lowerBoundFn(), Cut.belowValue(c2), Ordering.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iC == -1) {
            return null;
        }
        Range<C> range = (Range) this.a.get(iC);
        if (range.contains(c2)) {
            return range;
        }
        return null;
    }

    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    public Range<C> span() {
        if (this.a.isEmpty()) {
            throw new NoSuchElementException();
        }
        Cut cut = ((Range) this.a.get(0)).lowerBound;
        ImmutableList<Range<C>> immutableList = this.a;
        return Range.create(cut, ((Range) immutableList.get(immutableList.size() - 1)).upperBound);
    }

    /* JADX INFO: renamed from: subRangeSet, reason: from bridge method before code generation */
    public ImmutableRangeSet<C> m17subRangeSet(Range<C> range) {
        if (!isEmpty()) {
            Range<C> rangeSpan = span();
            if (range.encloses(rangeSpan)) {
                return this;
            }
            if (range.isConnected(rangeSpan)) {
                return new ImmutableRangeSet<>(a(range));
            }
        }
        return of();
    }

    public Object writeReplace() {
        return new SerializedForm(this.a);
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList, ImmutableRangeSet<C> immutableRangeSet) {
        this.a = immutableList;
        this.b = immutableRangeSet;
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return i1.O();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf(TreeRangeSet.create(iterable));
    }

    public ImmutableSortedSet<C> asSet(DiscreteDomain<C> discreteDomain) {
        k5.l.m(discreteDomain);
        if (isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range rangeCanonical = span().canonical(discreteDomain);
        if (rangeCanonical.hasLowerBound()) {
            if (!rangeCanonical.hasUpperBound()) {
                try {
                    discreteDomain.maxValue();
                } catch (NoSuchElementException unused) {
                    throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
                }
            }
            return new AsSet(discreteDomain);
        }
        throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
    }

    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public ImmutableRangeSet<C> difference(i2<C> i2Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(i2Var);
        return copyOf(treeRangeSetCreate);
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ImmutableRangeSet<C> intersection(i2<C> i2Var) {
        TreeRangeSet treeRangeSetCreate = TreeRangeSet.create(this);
        treeRangeSetCreate.removeAll(i2Var.complement());
        return copyOf(treeRangeSetCreate);
    }

    public ImmutableRangeSet<C> union(i2<C> i2Var) {
        return unionOf(y1.d(m15asRanges(), i2Var.asRanges()));
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        return new a().b(iterable).c();
    }
}
