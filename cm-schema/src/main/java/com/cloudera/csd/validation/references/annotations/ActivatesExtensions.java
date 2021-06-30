// Licensed to Cloudera, Inc. under one
// or more contributor license agreements.  See the NOTICE file
// distributed with this work for additional information
// regarding copyright ownership.  Cloudera, Inc. licenses this file
// to you under the Apache License, Version 2.0 (the
// "License"); you may not use this file except in compliance
// with the License.  You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
package com.cloudera.csd.validation.references.annotations;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import com.cloudera.csd.descriptors.dependencyExtension.DependencyExtension;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * Enabled special behavior for a DependencyExtension.
 * In some cases a particular DependencyExtension implies that one (of more)
 * additional extensions will also be activated contextually to the one
 * specifying this annotation, at the same descriptor level.
 *
 * This has an effect equivalent to explicitly declaring the additional
 * extensions in the SDL syntax, but in practice states a relation of dependency
 * from this extension to others.
 * This only works when the additional extensions do not require specifying
 * more parameters.
 */
@Target({ TYPE })
@Retention(RUNTIME)
public @interface ActivatesExtensions {

  Class<? extends DependencyExtension>[] value();
}
