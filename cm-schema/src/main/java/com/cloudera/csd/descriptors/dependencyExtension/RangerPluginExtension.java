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
import com.cloudera.csd.validation.references.annotations.ActivatesExtensions;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;

import org.hibernate.validator.constraints.NotBlank;

/**
 * This extension enables configuring a Ranger Plugin on this service.
 * Producing all the ranger plugin config files is responsibility of the CSD, and
 * can be done via the usual ConfigWriter definitions.
 * CM will additionally provide values for variables that can be used in
 * substitutions as necessary to produce ranger configs.
 * Provided variables: ${ranger_rest_url}, ${solr_audit_collection}
 * and ${ranger_base_audit_url}.
 */
@Referenced(type = ReferenceType.PARAMETER, as = {
    RangerPluginExtension.RANGER_REST_URL_VAR,
    RangerPluginExtension.SOLR_AUDIT_COLL_VAR,
    RangerPluginExtension.RANGER_BASE_AUDIT_URL_VAR
})
@InterfaceStability.Unstable
@ActivatesExtensions(ClusterInfoExtension.class)
public interface RangerPluginExtension extends DependencyExtension {

  String RANGER_REST_URL_VAR = "ranger_rest_url";
  String SOLR_AUDIT_COLL_VAR = "solr_audit_collection";
  String RANGER_BASE_AUDIT_URL_VAR = "ranger_base_audit_url";

  /**
   * This should match one of the known plugin types.
   * Check Ranger documentation for more information.
   */
  @NotBlank
  String getPluginType();
}
