package fi.solita.utils.query.generation;


import static fi.solita.utils.functional.Collections.newList;
import static fi.solita.utils.functional.Collections.newSet;
import static fi.solita.utils.functional.Functional.concat;
import static fi.solita.utils.functional.FunctionalM.with;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import fi.solita.utils.functional.Collections;
import fi.solita.utils.functional.Pair;
import fi.solita.utils.functional.SemiGroups;
import fi.solita.utils.functional.Tuple10;
import fi.solita.utils.functional.Tuple11;
import fi.solita.utils.functional.Tuple12;
import fi.solita.utils.functional.Tuple13;
import fi.solita.utils.functional.Tuple14;
import fi.solita.utils.functional.Tuple15;
import fi.solita.utils.functional.Tuple16;
import fi.solita.utils.functional.Tuple17;
import fi.solita.utils.functional.Tuple18;
import fi.solita.utils.functional.Tuple19;
import fi.solita.utils.functional.Tuple20;
import fi.solita.utils.functional.Tuple21;
import fi.solita.utils.functional.Tuple22;
import fi.solita.utils.functional.Tuple23;
import fi.solita.utils.functional.Tuple24;
import fi.solita.utils.functional.Tuple25;
import fi.solita.utils.functional.Tuple26;
import fi.solita.utils.functional.Tuple27;
import fi.solita.utils.functional.Tuple28;
import fi.solita.utils.functional.Tuple29;
import fi.solita.utils.functional.Tuple3;
import fi.solita.utils.functional.Tuple30;
import fi.solita.utils.functional.Tuple31;
import fi.solita.utils.functional.Tuple32;
import fi.solita.utils.functional.Tuple33;
import fi.solita.utils.functional.Tuple34;
import fi.solita.utils.functional.Tuple35;
import fi.solita.utils.functional.Tuple36;
import fi.solita.utils.functional.Tuple37;
import fi.solita.utils.functional.Tuple38;
import fi.solita.utils.functional.Tuple39;
import fi.solita.utils.functional.Tuple4;
import fi.solita.utils.functional.Tuple40;
import fi.solita.utils.functional.Tuple41;
import fi.solita.utils.functional.Tuple42;
import fi.solita.utils.functional.Tuple43;
import fi.solita.utils.functional.Tuple44;
import fi.solita.utils.functional.Tuple45;
import fi.solita.utils.functional.Tuple46;
import fi.solita.utils.functional.Tuple47;
import fi.solita.utils.functional.Tuple48;
import fi.solita.utils.functional.Tuple49;
import fi.solita.utils.functional.Tuple50;
import fi.solita.utils.functional.Tuple5;
import fi.solita.utils.functional.Tuple6;
import fi.solita.utils.functional.Tuple7;
import fi.solita.utils.functional.Tuple8;
import fi.solita.utils.functional.Tuple9;
import fi.solita.utils.query.IEntity;
import fi.solita.utils.query.backend.Type;

public abstract class NativeQuery<T> {

    public static final String ENTITY_RETURN_VALUE = "-";

    public final String query;
    public final Map<String, Pair<?, Optional<Type<?>>>> params;
    public final List<Pair<String, Optional<Type<?>>>> retvals;

    public NativeQuery(String query, Map<String, Pair<?, Optional<Type<?>>>> params, List<Pair<String, Optional<Type<?>>>> retvals) {
        this.query = query;
        this.params = params;
        this.retvals = retvals;
    }

    public static NativeQueryVoid of(String query) {
        return new NativeQueryVoid(query, Collections.<String, Pair<?, Optional<Type<?>>>>emptyMap());
    }

    public static class NativeQueryVoid extends ReturningNativeQuery<Void, NativeQueryVoid> {
        public NativeQueryVoid(String query, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, Collections.<Pair<String, Optional<Type<?>>>>emptyList(), params);
        }

        public <E extends IEntity<?>> NativeQuerySingleEntity<E> returns(Type<E> entityType) {
            return new NativeQuerySingleEntity<E>(query, withRetval(ENTITY_RETURN_VALUE, entityType), params);
        }
        
        public <E extends IEntity<?>> NativeQuerySingleEntity<Optional<E>> returnsOptional(Type.OptionalType<E> entityType) {
            return new NativeQuerySingleEntity<Optional<E>>(query, withRetval(ENTITY_RETURN_VALUE, entityType), params);
        }
        
        public NativeQueryT1<Object> returns(String alias) {
            return new NativeQueryT1<Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT1<T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT1<T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryVoid create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryVoid(query, params);
        }
    }

    public static class NativeQuerySingleEntity<T> extends ReturningNativeQuery<T, NativeQuerySingleEntity<T>> {
        public NativeQuerySingleEntity(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        @Override
        protected NativeQuerySingleEntity<T> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQuerySingleEntity<T>(query, retvals, params);
        }
    }

    public static class NativeQueryT1<T> extends ReturningNativeQuery<T, NativeQueryT1<T>> {
        public NativeQueryT1(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryPair<T,Object> returns(String alias) {
            return new NativeQueryPair<T,Object>(query, withRetval(alias), params);
        }

        public <R> NativeQueryPair<T,R> returns(String alias, Type<? extends R> type) {
            return new NativeQueryPair<T,R>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT1<T> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT1<T>(query, retvals, params);
        }
    }

    public static class NativeQueryPair<L,R> extends ReturningNativeQuery<Pair<L,R>, NativeQueryPair<L,R>> {
        public NativeQueryPair(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT3<L,R,Object> returns(String alias) {
            return new NativeQueryT3<L,R,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT3<L,R,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT3<L,R,T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryPair<L, R> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryPair<L, R>(query, retvals, params);
        }
    }

    public static class NativeQueryT3<T1,T2,T3> extends ReturningNativeQuery<Tuple3<T1,T2,T3>, NativeQueryT3<T1,T2,T3>> {
        public NativeQueryT3(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT4<T1,T2,T3,Object> returns(String alias) {
            return new NativeQueryT4<T1,T2,T3,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT4<T1,T2,T3,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT4<T1,T2,T3,T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT3<T1, T2, T3> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT3<T1, T2, T3>(query, retvals, params);
        }
    }

    public static class NativeQueryT4<T1,T2,T3,T4> extends ReturningNativeQuery<Tuple4<T1,T2,T3,T4>, NativeQueryT4<T1,T2,T3,T4>> {
        public NativeQueryT4(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT5<T1,T2,T3,T4,Object> returns(String alias) {
            return new NativeQueryT5<T1,T2,T3,T4,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT5<T1,T2,T3,T4,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT5<T1,T2,T3,T4,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT4<T1, T2, T3, T4> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT4<T1, T2, T3, T4>(query, retvals, params);
        }
    }

    public static class NativeQueryT5<T1,T2,T3,T4,T5> extends ReturningNativeQuery<Tuple5<T1,T2,T3,T4,T5>, NativeQueryT5<T1,T2,T3,T4,T5>> {
        public NativeQueryT5(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT6<T1,T2,T3,T4,T5,Object> returns(String alias) {
            return new NativeQueryT6<T1,T2,T3,T4,T5,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT6<T1,T2,T3,T4,T5,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT6<T1,T2,T3,T4,T5,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT5<T1, T2, T3, T4, T5> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT5<T1, T2, T3, T4, T5>(query, retvals, params);
        }
    }

    public static class NativeQueryT6<T1,T2,T3,T4,T5,T6> extends ReturningNativeQuery<Tuple6<T1,T2,T3,T4,T5,T6>, NativeQueryT6<T1,T2,T3,T4,T5,T6>> {
        public NativeQueryT6(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT7<T1,T2,T3,T4,T5,T6,Object> returns(String alias) {
            return new NativeQueryT7<T1,T2,T3,T4,T5,T6,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT7<T1,T2,T3,T4,T5,T6,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT7<T1,T2,T3,T4,T5,T6,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT6<T1, T2, T3, T4, T5, T6> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT6<T1, T2, T3, T4, T5, T6>(query, retvals, params);
        }
    }

    public static class NativeQueryT7<T1,T2,T3,T4,T5,T6,T7> extends ReturningNativeQuery<Tuple7<T1,T2,T3,T4,T5,T6,T7>, NativeQueryT7<T1,T2,T3,T4,T5,T6,T7>> {
        public NativeQueryT7(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,Object> returns(String alias) {
            return new NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT7<T1, T2, T3, T4, T5, T6, T7> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT7<T1, T2, T3, T4, T5, T6, T7>(query, retvals, params);
        }
    }

    public static class NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,T8> extends ReturningNativeQuery<Tuple8<T1,T2,T3,T4,T5,T6,T7,T8>, NativeQueryT8<T1,T2,T3,T4,T5,T6,T7,T8>> {
        public NativeQueryT8(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,Object> returns(String alias) {
            return new NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT8<T1, T2, T3, T4, T5, T6, T7, T8> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT8<T1, T2, T3, T4, T5, T6, T7, T8>(query, retvals, params);
        }
    }

    public static class NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,T9> extends ReturningNativeQuery<Tuple9<T1,T2,T3,T4,T5,T6,T7,T8,T9>, NativeQueryT9<T1,T2,T3,T4,T5,T6,T7,T8,T9>> {
        public NativeQueryT9(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,Object> returns(String alias) {
            return new NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT9<T1, T2, T3, T4, T5, T6, T7, T8, T9> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT9<T1, T2, T3, T4, T5, T6, T7, T8, T9>(query, retvals, params);
        }
    }


    public static class NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10> extends ReturningNativeQuery<Tuple10<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10>, NativeQueryT10<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10>> {
        public NativeQueryT10(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,Object> returns(String alias) {
            return new NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT10<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT10<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11> extends ReturningNativeQuery<Tuple11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11>, NativeQueryT11<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11>> {
        public NativeQueryT11(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,Object> returns(String alias) {
            return new NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT11<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT11<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12> extends ReturningNativeQuery<Tuple12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12>, NativeQueryT12<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12>> {
        public NativeQueryT12(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, Object> returns(String alias) {
            return new NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT12<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT12<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT13<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13> extends ReturningNativeQuery<Tuple13<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13>, NativeQueryT13<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13>> {
        public NativeQueryT13(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, Object> returns(String alias) {
            return new NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT13<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT14<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14> extends ReturningNativeQuery<Tuple14<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14>, NativeQueryT14<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14>> {
        public NativeQueryT14(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, Object> returns(String alias) {
            return new NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT14<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT15<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15> extends ReturningNativeQuery<Tuple15<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15>, NativeQueryT15<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15>> {
        public NativeQueryT15(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, Object> returns(String alias) {
            return new NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT15<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT16<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16> extends ReturningNativeQuery<Tuple16<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16>, NativeQueryT16<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16>> {
        public NativeQueryT16(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, Object> returns(String alias) {
            return new NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT16<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT17<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17> extends ReturningNativeQuery<Tuple17<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17>, NativeQueryT17<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17>> {
        public NativeQueryT17(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, Object> returns(String alias) {
            return new NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT17<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT18<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18> extends ReturningNativeQuery<Tuple18<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18>, NativeQueryT18<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18>> {
        public NativeQueryT18(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, Object> returns(String alias) {
            return new NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT18<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT19<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19> extends ReturningNativeQuery<Tuple19<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19>, NativeQueryT19<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19>> {
        public NativeQueryT19(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, Object> returns(String alias) {
            return new NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT19<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT20<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20> extends ReturningNativeQuery<Tuple20<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20>, NativeQueryT20<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20>> {
        public NativeQueryT20(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, Object> returns(String alias) {
            return new NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT20<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT21<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21> extends ReturningNativeQuery<Tuple21<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21>, NativeQueryT21<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21>> {
        public NativeQueryT21(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, Object> returns(String alias) {
            return new NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT21<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT22<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22> extends ReturningNativeQuery<Tuple22<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22>, NativeQueryT22<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22>> {
        public NativeQueryT22(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, Object> returns(String alias) {
            return new NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT22<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT23<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23> extends ReturningNativeQuery<Tuple23<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23>, NativeQueryT23<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23>> {
        public NativeQueryT23(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, Object> returns(String alias) {
            return new NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT23<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT24<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24> extends ReturningNativeQuery<Tuple24<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24>, NativeQueryT24<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24>> {
        public NativeQueryT24(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, Object> returns(String alias) {
            return new NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT24<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT25<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25> extends ReturningNativeQuery<Tuple25<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25>, NativeQueryT25<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25>> {
        public NativeQueryT25(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, Object> returns(String alias) {
            return new NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT25<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT26<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26> extends ReturningNativeQuery<Tuple26<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26>, NativeQueryT26<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26>> {
        public NativeQueryT26(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, Object> returns(String alias) {
            return new NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT26<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT27<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27> extends ReturningNativeQuery<Tuple27<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27>, NativeQueryT27<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27>> {
        public NativeQueryT27(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, Object> returns(String alias) {
            return new NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT27<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT28<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28> extends ReturningNativeQuery<Tuple28<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28>, NativeQueryT28<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28>> {
        public NativeQueryT28(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, Object> returns(String alias) {
            return new NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT28<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT29<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29> extends ReturningNativeQuery<Tuple29<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29>, NativeQueryT29<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29>> {
        public NativeQueryT29(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, Object> returns(String alias) {
            return new NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT29<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT30<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30> extends ReturningNativeQuery<Tuple30<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30>, NativeQueryT30<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30>> {
        public NativeQueryT30(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, Object> returns(String alias) {
            return new NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT30<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT31<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31> extends ReturningNativeQuery<Tuple31<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31>, NativeQueryT31<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31>> {
        public NativeQueryT31(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, Object> returns(String alias) {
            return new NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT31<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT32<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32> extends ReturningNativeQuery<Tuple32<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32>, NativeQueryT32<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32>> {
        public NativeQueryT32(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, Object> returns(String alias) {
            return new NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT32<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT33<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33> extends ReturningNativeQuery<Tuple33<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33>, NativeQueryT33<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33>> {
        public NativeQueryT33(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, Object> returns(String alias) {
            return new NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT33<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT34<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34> extends ReturningNativeQuery<Tuple34<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34>, NativeQueryT34<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34>> {
        public NativeQueryT34(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, Object> returns(String alias) {
            return new NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT34<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT35<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35> extends ReturningNativeQuery<Tuple35<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35>, NativeQueryT35<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35>> {
        public NativeQueryT35(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, Object> returns(String alias) {
            return new NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT35<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT36<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36> extends ReturningNativeQuery<Tuple36<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36>, NativeQueryT36<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36>> {
        public NativeQueryT36(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, Object> returns(String alias) {
            return new NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT36<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT37<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37> extends ReturningNativeQuery<Tuple37<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37>, NativeQueryT37<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37>> {
        public NativeQueryT37(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, Object> returns(String alias) {
            return new NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT37<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT38<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38> extends ReturningNativeQuery<Tuple38<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38>, NativeQueryT38<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38>> {
        public NativeQueryT38(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, Object> returns(String alias) {
            return new NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT38<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT39<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39> extends ReturningNativeQuery<Tuple39<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39>, NativeQueryT39<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39>> {
        public NativeQueryT39(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, Object> returns(String alias) {
            return new NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT39<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT40<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40> extends ReturningNativeQuery<Tuple40<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40>, NativeQueryT40<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40>> {
        public NativeQueryT40(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, Object> returns(String alias) {
            return new NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT40<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT41<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41> extends ReturningNativeQuery<Tuple41<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41>, NativeQueryT41<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41>> {
        public NativeQueryT41(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, Object> returns(String alias) {
            return new NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT41<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT42<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42> extends ReturningNativeQuery<Tuple42<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42>, NativeQueryT42<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42>> {
        public NativeQueryT42(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, Object> returns(String alias) {
            return new NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT42<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT43<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43> extends ReturningNativeQuery<Tuple43<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43>, NativeQueryT43<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43>> {
        public NativeQueryT43(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, Object> returns(String alias) {
            return new NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T>(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT43<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43>(query, retvals, params);
        }
    }
    
    public static class NativeQueryT44<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44> extends ReturningNativeQuery<Tuple44<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44>, NativeQueryT44<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44>> {
        public NativeQueryT44(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT45<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, Object> returns(String alias) {
            return new NativeQueryT45<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT45<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT45<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT44<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44>(query, retvals, params);
        }
    }

    public static class NativeQueryT45<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45> extends ReturningNativeQuery<Tuple45<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45>, NativeQueryT45<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45>> {
        public NativeQueryT45(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT46<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, Object> returns(String alias) {
            return new NativeQueryT46<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT46<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT46<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT45<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT45<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45>(query, retvals, params);
        }
    }

    public static class NativeQueryT46<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46> extends ReturningNativeQuery<Tuple46<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46>, NativeQueryT46<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46>> {
        public NativeQueryT46(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT47<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, Object> returns(String alias) {
            return new NativeQueryT47<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT47<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT47<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT46<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT46<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46>(query, retvals, params);
        }
    }

    public static class NativeQueryT47<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47> extends ReturningNativeQuery<Tuple47<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47>, NativeQueryT47<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47>> {
        public NativeQueryT47(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT48<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, Object> returns(String alias) {
            return new NativeQueryT48<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT48<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT48<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT47<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT47<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47>(query, retvals, params);
        }
    }

    public static class NativeQueryT48<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48> extends ReturningNativeQuery<Tuple48<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48>, NativeQueryT48<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48>> {
        public NativeQueryT48(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT49<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, Object> returns(String alias) {
            return new NativeQueryT49<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT49<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT49<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT48<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT48<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48>(query, retvals, params);
        }
    }

    public static class NativeQueryT49<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49> extends ReturningNativeQuery<Tuple49<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49>, NativeQueryT49<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49>> {
        public NativeQueryT49(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryT50<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49, Object> returns(String alias) {
            return new NativeQueryT50<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49, Object>(query, withRetval(alias), params);
        }

        public <T> NativeQueryT50<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49, T> returns(String alias, Type<? extends T> type) {
            return new NativeQueryT50<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49, T>(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT49<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT49<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49>(query, retvals, params);
        }
    }

    public static class NativeQueryT50<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49,T50> extends ReturningNativeQuery<Tuple50<T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12, T13, T14, T15, T16, T17, T18, T19, T20, T21, T22, T23, T24, T25, T26, T27, T28, T29, T30, T31, T32, T33, T34, T35, T36, T37, T38, T39, T40, T41, T42, T43, T44, T45, T46, T47, T48, T49, T50>, NativeQueryT50<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49,T50>> {
        public NativeQueryT50(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryBig returns(String alias) {
            return new NativeQueryBig(query, withRetval(alias), params);
        }

        public <T> NativeQueryBig returns(String alias, Type<? extends T> type) {
            return new NativeQueryBig(query, withRetval(alias, type), params);
        }

        @Override
        protected NativeQueryT50<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49,T50> create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryT50<T1,T2,T3,T4,T5,T6,T7,T8,T9,T10,T11,T12,T13,T14,T15,T16,T17,T18,T19,T20,T21,T22,T23,T24,T25,T26,T27,T28,T29,T30,T31,T32,T33,T34,T35,T36,T37,T38,T39,T40,T41,T42,T43,T44,T45,T46,T47,T48,T49,T50>(query, retvals, params);
        }
    }

    public static class NativeQueryBig extends ReturningNativeQuery<Object[], NativeQueryBig> {
        public NativeQueryBig(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, retvals, params);
        }

        public NativeQueryBig returns(String alias) {
            return new NativeQueryBig(query, withRetval(alias), params);
        }

        public <T> NativeQueryBig returns(String alias, Type<? extends T> type) {
            return new NativeQueryBig(query, withRetval(alias, type), params);
        }
        
        @Override
        protected NativeQueryBig create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            return new NativeQueryBig(query, retvals, params);
        }
    }

    public static abstract class ReturningNativeQuery<T, THIS> extends NativeQuery<T> {
        public ReturningNativeQuery(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params) {
            super(query, params, retvals);
        }

        public THIS setParameter(String name, Object val) {
            if (val == null || val instanceof Optional && !((Optional<?>)val).isPresent()) {
                throw new UnsupportedOperationException("Need an explicit type with a null/None value for: " + name);
            }
            return create(query, retvals, with(SemiGroups.<Pair<?,Optional<Type<?>>>>fail(), name, Pair.of(val, Optional.empty()), params));
        }

        @SuppressWarnings("unchecked")
        public <C> THIS setParameter(String name, C val, Type<? extends C> type) {
            if (type == null) {
                throw new NullPointerException("Type was null for param: " + name);
            }
            return create(query, retvals, with(SemiGroups.<Pair<?,Optional<Type<?>>>>fail(), name, Pair.of(val, (Optional<Type<?>>)(Object)Optional.of(type)), params));
        }

        public THIS setParameterList(String name, Collection<?> val) {
            if (val == null || val.isEmpty()) {
                throw new UnsupportedOperationException("Need an explicit type with a null/empty value for: " + name);
            }
            return create(query, retvals, with(SemiGroups.<Pair<?,Optional<Type<?>>>>fail(), name, Pair.of(val, Optional.empty()), params));
        }

        @SuppressWarnings("unchecked")
        public <C> THIS setParameterList(String name, Collection<C> val, Type<? extends C> type) {
            if (type == null) {
                throw new NullPointerException("Type was null for param: " + name);
            }
            return create(query, retvals, with(SemiGroups.<Pair<?,Optional<Type<?>>>>fail(), name, Pair.of(val, (Optional<Type<?>>)(Object)Optional.of(type)), params));
        }

        protected List<Pair<String, Optional<Type<?>>>> withRetval(String alias) {
            return newList(concat(retvals, newSet(Pair.of(alias, Optional.empty()))));
        }

        @SuppressWarnings("unchecked")
        protected List<Pair<String, Optional<Type<?>>>> withRetval(String alias, Type<?> type) {
            if (type == null) {
                throw new NullPointerException("Type was null for return value: " + alias);
            }
            return newList(concat(retvals, newSet(Pair.of(alias, (Optional<Type<?>>)(Object)Optional.of(type)))));
        }
        
        protected abstract THIS create(String query, List<Pair<String, Optional<Type<?>>>> retvals, Map<String, Pair<?, Optional<Type<?>>>> params);
    }
}
