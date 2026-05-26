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
package org.torpedoquery.jpa.internal.conditions;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.torpedoquery.core.QueryBuilder;
import org.torpedoquery.jpa.ComparableFunction;
import org.torpedoquery.jpa.Function;
import org.torpedoquery.jpa.OnGoingCollectionCondition;
import org.torpedoquery.jpa.OnGoingComparableCondition;
import org.torpedoquery.jpa.OnGoingLikeCondition;
import org.torpedoquery.jpa.OnGoingLogicalCondition;
import org.torpedoquery.jpa.OnGoingStringCondition;
import org.torpedoquery.jpa.Query;
import org.torpedoquery.jpa.internal.Condition;
import org.torpedoquery.jpa.internal.Parameter;
import org.torpedoquery.jpa.internal.Selector;
import org.torpedoquery.jpa.internal.conditions.LikeCondition.Type;
import org.torpedoquery.jpa.internal.selectors.NotSelector;
import org.torpedoquery.jpa.internal.selectors.SizeSelector;

public class ConditionBuilder<T> implements OnGoingComparableCondition<T>, OnGoingStringCondition<T>, OnGoingLikeCondition, OnGoingCollectionCondition<T>, Condition, Serializable {

    private Selector selector;

    private final LogicalCondition logicalCondition;

    private Condition condition;

    private boolean notLike;

    /**
     * <p>
     * Constructor for ConditionBuilder.
     * </p>
     *
     * @param builder  a {@link org.torpedoquery.core.QueryBuilder} object.
     * @param selector a {@link org.torpedoquery.jpa.internal.Selector} object.
     */
    public ConditionBuilder(QueryBuilder<T> builder, Selector<?> selector) {
        this.logicalCondition = new LogicalCondition(builder, this);
        this.selector = selector;
    }

    /**
     * <p>
     * Constructor for ConditionBuilder.
     * </p>
     *
     * @param logicalCondition a
     *                         {@link org.torpedoquery.jpa.internal.conditions.LogicalCondition}
     *                         object.
     * @param selector         a {@link org.torpedoquery.jpa.internal.Selector}
     *                         object.
     */
    public ConditionBuilder(LogicalCondition logicalCondition, Selector<?> selector) {
        this.logicalCondition = logicalCondition;
        this.selector = selector;
    }

    /**
     * <p>
     * Getter for the field <code>logicalCondition</code>.
     * </p>
     *
     * @return a {@link org.torpedoquery.jpa.internal.conditions.LogicalCondition}
     *         object.
     */
    public LogicalCondition getLogicalCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition eq(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition eq(Class<? extends T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition neq(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition neq(Class<? extends T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition lt(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition lte(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition gt(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition gte(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition in(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition in(Collection<T> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition in(Query<T> query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notIn(T... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notIn(Collection<T> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notIn(Query<T> subQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String createQueryFragment(AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private OnGoingLogicalCondition getOnGoingLogicalCondition(Condition condition) {
        this.condition = condition;
        return logicalCondition;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLikeCondition like() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition like(String likeValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLikeCondition notLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notLike(String notLikeValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LikeCondition createLike(Type type, String toMatch) {
        if (notLike) {
            return new NotLikeCondition(selector, selector.generateParameter(type.wrap(toMatch)));
        } else {
            return new LikeCondition(selector, selector.generateParameter(type.wrap(toMatch)));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition any(String toMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition startsWith(String toMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition endsWith(String toMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition isNotEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition memberOf(T member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingComparableCondition<Integer> size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition lt(ComparableFunction<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition lte(ComparableFunction<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition gt(ComparableFunction<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition gte(ComparableFunction<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition eq(Function<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition neq(Function<T> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition between(T from, T to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notBetween(T from, T to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition between(ComparableFunction<T> from, ComparableFunction<T> to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition notBetween(ComparableFunction<T> from, ComparableFunction<T> to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> QueryBuilder<T> getBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
