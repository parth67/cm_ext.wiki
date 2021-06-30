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

import com.fasterxml.jackson.annotation.JsonValue;
import com.google.common.base.CaseFormat;

public enum TlsCipherSuiteFormat {
  /**
   * A list of TLS cipher suites in a format acceptable to OpenSSL. This
   * colon-separated list uses the same names as "openssl ciphers".
   */
  OPENSSL,

  /**
   * A list of TLS cipher suites in a format acceptable to Java programs.
   * They look like TLS_W_X_WITH_Y_Z, where W = key agreement,
   * X = authentication, Y = symmetric key, and Z = HMAC.
   */
  JAVA,

  /**
   * A list of TLS cipher suites in a format where java-style cipher suites
   * are excluded from use instead of included.
   */
  JAVA_EXCLUDE;

  @JsonValue
  public String toJson() {
    return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name());
  }

}
