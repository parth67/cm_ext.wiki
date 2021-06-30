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
package com.cloudera.csd.validation.constraints.components;

import com.cloudera.csd.validation.constraints.URLIterable;
import com.cloudera.csd.validation.constraints.URLIterableValidator;
import com.google.common.annotations.VisibleForTesting;

import java.net.MalformedURLException;
import java.net.URL;

import javax.validation.ConstraintValidatorContext;

import org.apache.commons.lang.StringUtils;

/**
 * Uses java.net.URL to check syntax validity, therefore only
 * supported URL schemes will be valid.
 */
public class URLIterableValidatorImpl implements URLIterableValidator {

  @Override
  public void initialize(URLIterable annotation) {
  }

  @Override
  public boolean isValid(String url, ConstraintValidatorContext context) {
    if (StringUtils.isBlank(url)) {
      return false;
    }
    try {
      new URL(url);
      return true;
    } catch (MalformedURLException e) {
      addViolation(url, context);
      return false;
    }
  }

  @VisibleForTesting
  void addViolation(String url, ConstraintValidatorContext context) {
    context.disableDefaultConstraintViolation();
    context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
        .addBeanNode()
        .inIterable().atKey(url)
        .addConstraintViolation();
  }
}
