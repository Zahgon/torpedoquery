/**
 * Copyright (C) 2011 Xavier Jodoin (xavier@jodoin.me)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * @author xjodoin
 * @version $Id: $Id
 */
package org.torpedoquery.jpa;

import static org.torpedoquery.jpa.internal.TorpedoMagic.getTorpedoMethodHandler;
import static org.torpedoquery.jpa.internal.TorpedoMagic.setQuery;
import org.torpedoquery.core.QueryBuilder;
import org.torpedoquery.jpa.internal.Selector;
import org.torpedoquery.jpa.internal.TorpedoProxy;
import org.torpedoquery.jpa.internal.functions.CoalesceFunction;
import org.torpedoquery.jpa.internal.functions.DynamicInstantiationFunction;
import org.torpedoquery.jpa.internal.handlers.ArrayCallHandler;
import org.torpedoquery.jpa.internal.handlers.AscFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.AvgFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.ComparableConstantFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.ConstantFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.CustomFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.DescFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.DistinctFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.IndexFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.MathOperationHandler;
import org.torpedoquery.jpa.internal.handlers.MaxFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.MinFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.SubstringFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.SumFunctionHandler;
import org.torpedoquery.jpa.internal.handlers.ValueHandler;
import org.torpedoquery.jpa.internal.utils.TorpedoMethodHandler;

public class TorpedoFunction {

    // JPA Functions
    /**
     * <p>count.</p>
     *
     * @param object a {@link java.lang.Object} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<Long> count(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>sum.</p>
     *
     * @param number a T object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> sum(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>sum.</p>
     *
     * @param number a {@link org.torpedoquery.jpa.Function} object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> sum(Function<T> number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>min.</p>
     *
     * @param number a T object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> min(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>min.</p>
     *
     * @param number a {@link org.torpedoquery.jpa.Function} object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> min(Function<T> number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>max.</p>
     *
     * @param number a T object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> max(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>max.</p>
     *
     * @param number a {@link org.torpedoquery.jpa.Function} object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> max(Function<T> number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>avg.</p>
     *
     * @param number a T object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> avg(T number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>avg.</p>
     *
     * @param number a {@link org.torpedoquery.jpa.Function} object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> avg(Function<T> number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>coalesce.</p>
     *
     * @param values a E object.
     * @param <T> a T object.
     * @return a E object.
     * @param <E> a E object.
     */
    public static <T, E extends Function<T>> E coalesce(E... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>coalesce.</p>
     *
     * @param values a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> coalesce(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> CoalesceFunction<T> getCoalesceFunction(T... values) {
        final CoalesceFunction coalesceFunction = new CoalesceFunction();
        getTorpedoMethodHandler().handle(new ArrayCallHandler(new ValueHandler<Void>() {

            @Override
            public Void handle(TorpedoProxy proxy, QueryBuilder queryBuilder, Selector selector) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, values));
        return coalesceFunction;
    }

    private static <T> DynamicInstantiationFunction<T> getDynamicInstantiationFunction(T val) {
        final DynamicInstantiationFunction<T> dynFunction = new DynamicInstantiationFunction<>(val);
        TorpedoMethodHandler torpedoMethodHandler = getTorpedoMethodHandler();
        Object[] params = torpedoMethodHandler.params();
        torpedoMethodHandler.handle(new ArrayCallHandler(new ValueHandler<Void>() {

            @Override
            public Void handle(TorpedoProxy proxy, QueryBuilder queryBuilder, Selector selector) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, params));
        return dynFunction;
    }

    /**
     *  Hibernate calls this "dynamic instantiation". JPQL supports some of this feature and calls it a "constructor expression".
     *
     *  dyn(new ProjectionEntity(
     * 				param(entity.getCode()), param(entity.getIntegerField())
     *
     *  Important: you need to wrap each constructor parameter with a param() call
     *
     *  @param object a T object.
     *  @param <T> a T object.
     *  @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> dyn(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>distinct.</p>
     *
     * @param object a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> distinct(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>constant.</p>
     *
     * @param constant a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> constant(T constant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>constant.</p>
     *
     * @param constant a T object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<T> constant(T constant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>index.</p>
     *
     * @param object a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     */
    public static <T> ComparableFunction<Integer> index(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use this method to call functions witch are not supported natively by
     * Torpedo
     *
     * @return your custom function
     * @param name a {@link java.lang.String} object.
     * @param returnType a {@link java.lang.Class} object.
     * @param value a {@link java.lang.Object} object.
     * @param <T> a T object.
     */
    public static <T> Function<T> function(String name, Class<T> returnType, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>comparableFunction.</p>
     *
     * @param name a {@link java.lang.String} object.
     * @param returnType a {@link java.lang.Class} object.
     * @param value a {@link java.lang.Object} object.
     * @param <V> a V object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     * @param <T> a T object.
     */
    public static <V, T extends Comparable<V>> ComparableFunction<V> comparableFunction(String name, Class<V> returnType, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // orderBy function
    /**
     * <p>asc.</p>
     *
     * @param object a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> asc(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>desc.</p>
     *
     * @param object a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static <T> Function<T> desc(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // math operation
    /**
     * <p>operation.</p>
     *
     * @param left a T object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.OnGoingMathOperation} object.
     */
    public static <T> OnGoingMathOperation<T> operation(T left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>operation.</p>
     *
     * @param left a {@link org.torpedoquery.jpa.Function} object.
     * @param <T> a T object.
     * @return a {@link org.torpedoquery.jpa.OnGoingMathOperation} object.
     */
    public static <T> OnGoingMathOperation<T> operation(Function<T> left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // string functions
    // substring(), trim(), lower(), upper(), length()
    /**
     * <p>trim.</p>
     *
     * @param field a {@link java.lang.String} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> trim(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>trim.</p>
     *
     * @param function a {@link org.torpedoquery.jpa.Function} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> trim(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>lower.</p>
     *
     * @param field a {@link java.lang.String} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> lower(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>lower.</p>
     *
     * @param function a {@link org.torpedoquery.jpa.Function} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> lower(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>upper.</p>
     *
     * @param field a {@link java.lang.String} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> upper(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>upper.</p>
     *
     * @param function a {@link org.torpedoquery.jpa.Function} object.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> upper(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>length.</p>
     *
     * @param field a {@link java.lang.String} object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     */
    public static ComparableFunction<Integer> length(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>length.</p>
     *
     * @param function a {@link org.torpedoquery.jpa.Function} object.
     * @return a {@link org.torpedoquery.jpa.ComparableFunction} object.
     */
    public static ComparableFunction<Integer> length(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>substring.</p>
     *
     * @param param a {@link java.lang.String} object.
     * @param beginIndex a int.
     * @param endIndex a int.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> substring(String param, int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>substring.</p>
     *
     * @param param a {@link org.torpedoquery.jpa.Function} object.
     * @param beginIndex a int.
     * @param endIndex a int.
     * @return a {@link org.torpedoquery.jpa.Function} object.
     */
    public static Function<String> substring(Function<String> param, int beginIndex, int endIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
