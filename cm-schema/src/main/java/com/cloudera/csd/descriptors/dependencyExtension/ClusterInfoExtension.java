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
package com.cloudera.csd.descriptors.dependencyExtension;

import com.cloudera.csd.descriptors.InterfaceStability;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;

/**
 * This extension provides some cluster information.
 * The values of certain cluster attributes are made available as CSD variables to be
 * used for PARAMETER substitutions.
 */
@Referenced(type = ReferenceType.PARAMETER, as = {
    ClusterInfoExtension.CLUSTER_CDH_VERSION_VAR,
    ClusterInfoExtension.CLUSTER_NAME_VAR,
    ClusterInfoExtension.CLUSTER_DISPLAY_NAME_VAR
})
@InterfaceStability.Unstable
public interface ClusterInfoExtension extends DependencyExtension {

  String CLUSTER_CDH_VERSION_VAR = "cluster_cdh_version";
  String CLUSTER_NAME_VAR = "cluster_name";
  String CLUSTER_DISPLAY_NAME_VAR = "cluster_display_name";
}
