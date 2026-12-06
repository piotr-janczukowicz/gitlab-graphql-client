package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDataVisualizationWeightEnumTest extends AbstractClosedStringEnumTest<GitLabDataVisualizationWeightEnum> {

    GitLabDataVisualizationWeightEnumTest() {
        super(
                GitLabDataVisualizationWeightEnum.class,
                GitLabDataVisualizationWeightEnum::of,
                GitLabDataVisualizationWeightEnum::value,
                "unknown-value");
    }
}
