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
package org.torpedoquery.jpa.internal.utils;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class SerializableMethod implements Serializable {

    private static final long serialVersionUID = 6005610965006048445L;

    private final Class<?> declaringClass;

    private final String methodName;

    private final Class<?>[] parameterTypes;

    private final Class<?> returnType;

    private final Class<?>[] exceptionTypes;

    private final boolean isVarArgs;

    private final boolean isAbstract;

    /**
     * <p>Constructor for SerializableMethod.</p>
     *
     * @param method a {@link java.lang.reflect.Method} object.
     */
    public SerializableMethod(Method method) {
        declaringClass = method.getDeclaringClass();
        methodName = method.getName();
        parameterTypes = method.getParameterTypes();
        returnType = method.getReturnType();
        exceptionTypes = method.getExceptionTypes();
        isVarArgs = method.isVarArgs();
        isAbstract = (method.getModifiers() & Modifier.ABSTRACT) != 0;
    }

    /**
     * <p>getName.</p>
     *
     * @return a {@link java.lang.String} object.
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>Getter for the field <code>returnType</code>.</p>
     *
     * @return a {@link java.lang.Class} object.
     */
    public Class<?> getReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>Getter for the field <code>parameterTypes</code>.</p>
     *
     * @return an array of {@link java.lang.Class} objects.
     */
    public Class<?>[] getParameterTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>Getter for the field <code>exceptionTypes</code>.</p>
     *
     * @return an array of {@link java.lang.Class} objects.
     */
    public Class<?>[] getExceptionTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>isVarArgs.</p>
     *
     * @return a boolean.
     */
    public boolean isVarArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>isAbstract.</p>
     *
     * @return a boolean.
     */
    public boolean isAbstract() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <p>getJavaMethod.</p>
     *
     * @return a {@link java.lang.reflect.Method} object.
     */
    public Method getJavaMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
