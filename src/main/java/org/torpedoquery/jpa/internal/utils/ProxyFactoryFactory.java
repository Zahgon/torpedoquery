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

import java.lang.reflect.Method;
import java.util.ArrayList;
import javassist.util.proxy.MethodFilter;
import javassist.util.proxy.MethodHandler;
import javassist.util.proxy.Proxy;
import javassist.util.proxy.ProxyFactory.ClassLoaderProvider;
import org.objenesis.ObjenesisHelper;

public class ProxyFactoryFactory {

    private final ClassLoaderProvider classLoaderProvider;

    private final MethodFilter methodFilter;

    /**
     * <p>Constructor for ProxyFactoryFactory.</p>
     *
     * @param classLoaderProvider a {@link javassist.util.proxy.ProxyFactory.ClassLoaderProvider} object.
     */
    public ProxyFactoryFactory(ClassLoaderProvider classLoaderProvider) {
        this.classLoaderProvider = classLoaderProvider;
        methodFilter = new MethodFilter() {

            @Override
            public boolean isHandled(Method m) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    /**
     * You can pass only one Super class
     *
     * @param classes a {@link java.lang.Class} object.
     * @param methodHandler a {@link javassist.util.proxy.MethodHandler} object.
     * @param <T> a T object.
     * @return a T object.
     */
    public <T> T createProxy(MethodHandler methodHandler, Class<?>... classes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
