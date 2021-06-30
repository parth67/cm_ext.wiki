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
 * This extension enables consumer services to receive special information
 * about an Atlas service.
 *
 * First a search for Atlas is done on the dependency chain; if nothing
 * is found then a search is done on the cluster for the first Atlas
 * service found.
 * Note: this lookup logic is non-standard to allow solving a special case
 * of cyclic dependencies involving Ranger.
 *
 * CM will provide values for additional variables that can be used in
 * substitutions as necessary to produce ranger configs.
 * Provided variables: ${atlas_rest_url}, ${atlas_kafka_bootstrap_servers},
 * ${atlas_kafka_zk_connect}
 */
@Referenced(type = ReferenceType.PARAMETER, as = {
    AtlasDependencyExtension.ATLAS_REST_URL_VAR,
    AtlasDependencyExtension.KAFKA_BOOTSTRAP_SERVERS_VAR,
    AtlasDependencyExtension.KAKFA_ZK_CONNECT_VAR
})
@InterfaceStability.Unstable
public interface AtlasDependencyExtension extends DependencyExtension {

  String ATLAS_REST_URL_VAR = "atlas_rest_url";
  String KAFKA_BOOTSTRAP_SERVERS_VAR = "atlas_kafka_bootstrap_servers";
  String KAKFA_ZK_CONNECT_VAR = "atlas_kafka_zk_connect";

  /**
   * When true enables the special lookup behavior that will allow
   * searching a non-dependency Atlas service in the cluster
   */
  boolean isSearchOutsideDependencyChain();
}
