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

/**
 * A CSD can provide what is known in Cloudera Manager as a "service connector".
 * Such connectors are special integration points which can extend a nominal
 * service interface with special features (eg. ProvidesKms).
 * Note, the term 'enable' might be more accurate than 'provide' since the behavior
 * is not actually in the CSD service, but is coded in CM internals.
 */
public interface ConnectorProviderDescriptor {

  String getConnectorType();

}
