package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCdEnvironmentStatusTest extends AbstractClosedStringEnumTest<GitLabCdEnvironmentStatus> {

    GitLabCdEnvironmentStatusTest() {
        super(
                GitLabCdEnvironmentStatus.class,
                GitLabCdEnvironmentStatus::of,
                GitLabCdEnvironmentStatus::value,
                "unknown-value");
    }
}
