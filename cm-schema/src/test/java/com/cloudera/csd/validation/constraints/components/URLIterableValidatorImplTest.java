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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyZeroInteractions;
import static org.mockito.Mockito.when;

import javax.validation.ConstraintValidatorContext;
import javax.validation.ConstraintValidatorContext.ConstraintViolationBuilder;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.runners.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class URLIterableValidatorImplTest {

  @Mock
  private ConstraintViolationBuilder builder;
  @Mock
  private ConstraintViolationBuilder.LeafNodeBuilderCustomizableContext leafBuilder;
  @Mock
  private ConstraintViolationBuilder.LeafNodeContextBuilder lncBuilder;
  @Mock
  private ConstraintViolationBuilder.LeafNodeBuilderDefinedContext lnbdContext;
  @Mock
  private ConstraintValidatorContext context;

  @Spy
  @InjectMocks
  private URLIterableValidatorImpl validator;


 private void setupMocks(String url) {
    when(context.buildConstraintViolationWithTemplate(anyString())).thenReturn(builder);
    when(builder.addBeanNode()).thenReturn(leafBuilder);
    when(leafBuilder.inIterable()).thenReturn(lncBuilder);
    when(lncBuilder.atKey(url)).thenReturn(lnbdContext);
    when(lnbdContext.addConstraintViolation()).thenReturn(context);
  }

  @Test
  public void testValidURLs() {
    assertTrue(validator.isValid("http://cloudera.com/some/path", context));
    verifyZeroInteractions(context);
  }

  @Test
  public void testInvalidURLs() {
    final String URL = "p:/bogusname/some/:499";
    setupMocks(URL);
    assertFalse(validator.isValid(URL, context));
    verify(validator).addViolation(URL, context);
    verify(lncBuilder).atKey(URL);
  }
}