package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemRelatedLinkTypeTest extends AbstractClosedStringEnumTest<GitLabWorkItemRelatedLinkType> {

    GitLabWorkItemRelatedLinkTypeTest() {
        super(
                GitLabWorkItemRelatedLinkType.class,
                GitLabWorkItemRelatedLinkType::of,
                GitLabWorkItemRelatedLinkType::value,
                "unknown-value");
    }
}
