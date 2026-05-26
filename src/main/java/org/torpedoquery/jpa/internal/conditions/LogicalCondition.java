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

import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.torpedoquery.core.QueryBuilder;
import org.torpedoquery.jpa.ComparableFunction;
import org.torpedoquery.jpa.Function;
import org.torpedoquery.jpa.OnGoingCollectionCondition;
import org.torpedoquery.jpa.OnGoingComparableCondition;
import org.torpedoquery.jpa.OnGoingLogicalCondition;
import org.torpedoquery.jpa.OnGoingStringCondition;
import org.torpedoquery.jpa.ValueOnGoingCondition;
import org.torpedoquery.jpa.internal.Condition;
import org.torpedoquery.jpa.internal.Parameter;

public class LogicalCondition<E> implements OnGoingLogicalCondition, Condition {

    private Condition condition;

    private final QueryBuilder<E> builder;

    /**
     * <p>Constructor for LogicalCondition.</p>
     *
     * @param builder a {@link org.torpedoquery.core.QueryBuilder} object.
     * @param condition a {@link org.torpedoquery.jpa.internal.Condition} object.
     */
    public LogicalCondition(QueryBuilder<E> builder, Condition condition) {
        this.builder = builder;
        this.condition = condition;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T1> ValueOnGoingCondition<T1> and(T1 property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T1> ValueOnGoingCondition<T1> or(T1 property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <V, T extends Comparable<V>> OnGoingComparableCondition<V> and(T property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <V, T extends Comparable<V>> OnGoingComparableCondition<V> or(T property) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public String createQueryFragment(AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition and(OnGoingLogicalCondition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition or(OnGoingLogicalCondition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingStringCondition<String> and(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingStringCondition<String> and(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingStringCondition<String> or(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingStringCondition<String> or(Function<String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T1> OnGoingCollectionCondition<T1> and(Collection<T1> object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T1> OnGoingCollectionCondition<T1> or(Collection<T1> object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <V, T extends Comparable<V>> OnGoingComparableCondition<V> and(ComparableFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <V, T extends Comparable<V>> OnGoingComparableCondition<V> or(ComparableFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * <p>Getter for the field <code>builder</code>.</p>
     */
    @Override
    public QueryBuilder<E> getBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
