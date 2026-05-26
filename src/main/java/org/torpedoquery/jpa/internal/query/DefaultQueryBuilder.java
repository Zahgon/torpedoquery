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

import static org.torpedoquery.jpa.internal.conditions.ConditionHelper.getConditionClause;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import javax.persistence.Entity;
import org.torpedoquery.core.QueryBuilder;
import org.torpedoquery.jpa.OnGoingLogicalCondition;
import org.torpedoquery.jpa.internal.Condition;
import org.torpedoquery.jpa.internal.Join;
import org.torpedoquery.jpa.internal.conditions.ConditionBuilder;

public class DefaultQueryBuilder<T> implements QueryBuilder<T> {

    private final Class<?> toQuery;

    private final List<Join> joins = new ArrayList<>();

    private ConditionBuilder<T> whereClause;

    private ConditionBuilder<T> withClause;

    private String alias;

    private OrderBy orderBy;

    private GroupBy groupBy;

    /**
     * <p>
     * Constructor for DefaultQueryBuilder.
     * </p>
     *
     * @param toQuery a {@link java.lang.Class} object.
     */
    public DefaultQueryBuilder(Class<?> toQuery) {
        this.toQuery = toQuery;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getEntityName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.torpedoquery.jpa.internal.query.QueryBuilder#appendOrderBy(java.lang.
	 * StringBuilder, java.util.concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public String appendOrderBy(StringBuilder builder, AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.torpedoquery.jpa.internal.query.QueryBuilder#appendGroupBy(java.lang.
	 * StringBuilder, java.util.concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public String appendGroupBy(StringBuilder builder, AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#appendWhereClause(java.
	 * lang.StringBuilder, java.util.concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public StringBuilder appendWhereClause(StringBuilder builder, AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#getAlias(java.util.
	 * concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public String getAlias(AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.torpedoquery.jpa.internal.query.QueryBuilder#addJoin(org.torpedoquery
	 * .jpa.internal.Join)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public void addJoin(Join innerJoin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#hasSubJoin()
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hasSubJoin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#getJoins(java.util.
	 * concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public String getJoins(AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#setWhereClause(org.
	 * torpedoquery.jpa.internal.conditions.ConditionBuilder)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public void setWhereClause(ConditionBuilder<T> whereClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#getValueParameters()
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public List<ValueParameter<?>> getValueParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void feedValueParameters(List<ValueParameter<?>> valueParameters, Condition clauseCondition) {
        if (clauseCondition != null) {
            valueParameters.addAll(clauseCondition.getValueParameters());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setOrderBy(OrderBy orderBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#setGroupBy(org.
	 * torpedoquery.jpa.internal.query.GroupBy)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public void setGroupBy(GroupBy groupBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#setWithClause(org.
	 * torpedoquery.jpa.internal.conditions.ConditionBuilder)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public void setWithClause(ConditionBuilder<T> withClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see org.torpedoquery.jpa.internal.query.QueryBuilder#hasWithClause()
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean hasWithClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
	 * (non-Javadoc)
	 * 
	 * @see
	 * org.torpedoquery.jpa.internal.query.QueryBuilder#getWithClause(java.util.
	 * concurrent.atomic.AtomicInteger)
	 */
    /**
     * {@inheritDoc}
     */
    @Override
    public String getWithClause(AtomicInteger incrementor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<OnGoingLogicalCondition> condition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
