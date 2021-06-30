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
package com.cloudera.csd.descriptors;

import static com.cloudera.csd.validation.references.annotations.SubstitutionType.HOST;
import static com.cloudera.csd.validation.references.annotations.SubstitutionType.PARAMETERS;

import com.cloudera.csd.validation.constraints.Expression;
import com.cloudera.csd.validation.references.annotations.AvailableSubstitutions;

/**
 * Describes the HTTP source context. Either HTTP or HTTPS Url should be
 * provided. They could be provided both as there is a flag indicating which to
 * use.
 */
@Expression("httpUrl != null or httpsUrl != null")
public interface HttpSourceDescriptor {
  /**
   * The URL when the service is not using SSL for its web endpoint. Normally
   * this is "http://${host}:${port}${path}". Parameters will be evaluated
   * within the context of the corresponding CSD defined role. Role params as
   * well as service params can be referenced.
   *
   * @return HTTP endpoint URL
   */
  @AvailableSubstitutions(type={PARAMETERS, HOST})
  String getHttpUrl();

  /**
   * The URL when the service is using SSL for its web endpoint. Normally this
   * is "https://${host}:${port}${path}". Parameters will be evaluated within
   * the context of the corresponding CSD defined role. Role params as well as
   * service params can be referenced.
   *
   * @return HTTPS endpoint URL
   */
  @AvailableSubstitutions(type={PARAMETERS, HOST})
  String getHttpsUrl();

  /**
   * Optional. Whether SSL should be used. If not provided, by default metrics
   * are assumed to be collected from HTTP endpoint.
   *
   * @return This string support PARAMETERS substitution. It could be like
   *         ${ssl.enabled} or simply "true"/"false".
   */
  @AvailableSubstitutions(type={PARAMETERS})
  String getSslEnabled();
}
