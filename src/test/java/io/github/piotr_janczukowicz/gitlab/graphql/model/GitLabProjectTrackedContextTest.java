package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectTrackedContextTest extends AbstractClosedStringEnumTest<GitLabProjectTrackedContext> {

    GitLabProjectTrackedContextTest() {
        super(
                GitLabProjectTrackedContext.class,
                GitLabProjectTrackedContext::of,
                GitLabProjectTrackedContext::value,
                "unknown-value");
    }
}
