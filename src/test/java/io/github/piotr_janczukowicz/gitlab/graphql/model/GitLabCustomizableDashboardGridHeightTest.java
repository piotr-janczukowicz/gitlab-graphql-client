package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCustomizableDashboardGridHeightTest
        extends AbstractOpenStringEnumTest<GitLabCustomizableDashboardGridHeight> {

    GitLabCustomizableDashboardGridHeightTest() {
        super(
                GitLabCustomizableDashboardGridHeight.class,
                GitLabCustomizableDashboardGridHeight::of,
                GitLabCustomizableDashboardGridHeight::value,
                "unknown-value",
                GitLabCustomizableDashboardGridHeight.UNRECOGNIZED);
    }
}
