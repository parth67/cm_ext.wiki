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
package com.cloudera.csd;

import static org.junit.Assert.*;

import com.cloudera.csd.StringInterpolator.VariableProvider;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

import java.util.List;
import java.util.Map;

import org.junit.Test;

public class StringInterpolatorTest {
  private Map<String, String> objects = ImmutableMap.<String, String>builder()
      .put("var1", "value1")
      .put("var2", "value2")
      .put("varX", "${var1} and ${var2}")
      .put("badX", "${badY}")
      .put("badY", "${badX}")
      .put("outer1", "Outer${inner1}")
      .put("inner1", "InnerVal1")
      .build();

  private VariableProvider provider = new MapVariableProvider();

  private StringInterpolator interpolator = new StringInterpolator();

  @Test
  public void testInterpolate() {
    assertEquals("My value1 is value2", interp("My ${var1} is ${var2}"));
  }

  @Test
  public void testInterpolateMultiple() {
    assertEquals("My value1 is value2 value1",
        interp("My ${var1} is ${var2} ${var1}"));
  }

  @Test
  public void testMultipassSimple() {
    // this case is "linear"
    assertEquals("Multipass X is value1 and value2",
        interpolator.interpolate("Multipass X is ${varX}", objects, true));
  }

  @Test
  public void testMultipassComplex() {
    // this case requires correct handling of position during replacement
    assertEquals("OuterInnerVal1,value2",
        interpolator.interpolate("${outer1},${var2}", objects, true));
  }

  @Test(expected = IllegalStateException.class)
  public void testMultipassInfiniteCycleDetection() {
    interpolator.interpolate("Cycle ${badX}", objects, true);
  }

  @Test
  public void testInterpolateNoVars() {
    assertEquals("Stuff is rad", interp("Stuff is rad"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInterpolateBadVars() {
    interp("My ${badArg}, ${var1}");
  }

  @Test
  public void testInterpolateValues() {
    Map<String, String> map = ImmutableMap.of(
            "key1", "This is ${var1}",
            "key2", "This is ${var2}");

    Map<String, String> convertedMap = ImmutableMap.of(
            "key1", "This is value1",
            "key2", "This is value2");
    assertEquals(convertedMap,
            interpolator.interpolateValues(map, provider));
  }

  @Test
  public void testInterpolateValuesNull() {
    assertEquals(ImmutableMap.<String, String>of(),
            interpolator.interpolateValues(null, provider));
  }

  @Test
  public void testInterpolateList() {
    List<String> list = ImmutableList.of("This is ${var1}",
                                         "This is ${var2}");
    List<String> convertedList = ImmutableList.of("This is value1",
                                                  "This is value2");
    assertEquals(convertedList,
            interpolator.interpolateList(list, provider));
  }

  @Test
  public void testInterpolateListNull() {
    assertEquals(ImmutableList.<String>of(),
                 interpolator.interpolateList(null, provider));
  }

  @Test
  public void testGetVariables() {
    assertEquals(ImmutableSet.of("var", "var2"),
                 interpolator.getVariables(
                 "This is a ${var} and ${var2} and ${var}"));
  }

  @Test
  public void shouldQuoteSpecialChars() {
    Map<String, String> vars = ImmutableMap.of(
        "key1", "value$1\\2");
    assertEquals("value$1\\2", interpolator.interpolate("${key1}", vars));
  }

  private String interp(String template) {
    return interpolator.interpolate(template, objects);
  }

  public class MapVariableProvider implements VariableProvider {
    public String provide(String variableName) {
      return objects.get(variableName);
    }
  }
}
