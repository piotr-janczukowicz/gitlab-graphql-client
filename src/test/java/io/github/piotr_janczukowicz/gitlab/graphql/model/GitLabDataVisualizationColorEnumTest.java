package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDataVisualizationColorEnumTest extends AbstractClosedStringEnumTest<GitLabDataVisualizationColorEnum> {

    GitLabDataVisualizationColorEnumTest() {
        super(
                GitLabDataVisualizationColorEnum.class,
                GitLabDataVisualizationColorEnum::of,
                GitLabDataVisualizationColorEnum::value,
                "unknown-value");
    }
}
