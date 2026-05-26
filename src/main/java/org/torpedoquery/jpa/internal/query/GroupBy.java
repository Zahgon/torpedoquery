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
package org.torpedoquery.jpa.internal.query;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.torpedoquery.core.QueryBuilder;
import org.torpedoquery.jpa.ComparableFunction;
import org.torpedoquery.jpa.Function;
import org.torpedoquery.jpa.OnGoingCollectionCondition;
import org.torpedoquery.jpa.OnGoingComparableCondition;
import org.torpedoquery.jpa.OnGoingGroupByCondition;
import org.torpedoquery.jpa.OnGoingLogicalCondition;
import org.torpedoquery.jpa.OnGoingStringCondition;
import org.torpedoquery.jpa.ValueOnGoingCondition;
import org.torpedoquery.jpa.internal.Condition;
import org.torpedoquery.jpa.internal.Selector;
import org.torpedoquery.jpa.internal.conditions.ConditionBuilder;
import org.torpedoquery.jpa.internal.conditions.ConditionHelper;
import org.torpedoquery.jpa.internal.conditions.GroupingCondition;
import org.torpedoquery.jpa.internal.conditions.LogicalCondition;

public class GroupBy implements OnGoingGroupByCondition {

    private final List<Selector> groups = new ArrayList<>();

    private ConditionBuilder havingCondition;

    /**
     * <p>createQueryFragment.</p>
     *
     * @param builder a {@link java.lang.StringBuilder} object.
     * @param incrementor a {@link java.util.concurrent.atomic.AtomicInteger} object.
     * @return a {@link java.lang.String} object.
     */
    public String createQueryFragment(StringBuilder builder, AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>addGroup.</p>
     *
     * @param selector a {@link org.torpedoquery.jpa.internal.Selector} object.
     */
    public void addGroup(Selector selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> ValueOnGoingCondition<T> having(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <V, T extends Comparable<V>> OnGoingComparableCondition<V> having(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingStringCondition<String> having(String object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> OnGoingCollectionCondition<T> having(Collection<T> object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> ValueOnGoingCondition<T> having(Function<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T extends Comparable<?>> OnGoingComparableCondition<T> having(ComparableFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OnGoingLogicalCondition having(OnGoingLogicalCondition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>getCondition.</p>
     *
     * @return a {@link org.torpedoquery.jpa.internal.Condition} object.
     */
    public Condition getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
