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

import static com.cloudera.csd.validation.references.annotations.SubstitutionType.PARAMETERS;

import com.cloudera.csd.validation.constraints.Expression;
import com.cloudera.csd.validation.references.annotations.AvailableSubstitutions;

import javax.annotation.Nullable;
import javax.validation.Valid;

/**
 * Wrapper for metrics collection configurations.
 */
@Expression("(httpSource != null and fileSource == null) or "
    + "(fileSource != null and httpSource == null)")
public interface MetricsSourceDescriptor {
  /**
   * Optional. Whether metrics are currently available at the source. This is
   * typically used when there is a parameter for the service to control whether
   * the metrics publishing should be on or off.
   *
   * @return This string support PARAMETERS substitution. It could be like
   *         ${ssl.enabled} or simply "true"/"false". The default value would be
   *         true.
   */
  @AvailableSubstitutions(type = { PARAMETERS })
  String getMetricsAvailable();

  /**
   * Indicate in which format the metrics values are exposed, so
   * that CM could use corresponding parser to collect the values.
   * By default, the metrics should be in simple key value format.
   */
  @Nullable
  String getMetricsFormat();

  /**
   * Services that export metrics through web server must define this
   * HTTPSource.
   *
   * @return HttpSourceDescriptor
   */
  @Valid
  HttpSourceDescriptor getHttpSource();

  /**
   * Services that export metrics through sample files must define this
   * FileSource.
   *
   * @return FileSourceDescriptor
   */
  @Valid
  FileSourceDescriptor getFileSource();
}
