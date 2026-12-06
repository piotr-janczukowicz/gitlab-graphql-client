package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIssueCreationIterationWildcardIdTest
        extends AbstractClosedStringEnumTest<GitLabIssueCreationIterationWildcardId> {

    GitLabIssueCreationIterationWildcardIdTest() {
        super(
                GitLabIssueCreationIterationWildcardId.class,
                GitLabIssueCreationIterationWildcardId::of,
                GitLabIssueCreationIterationWildcardId::value,
                "unknown-value");
    }
}
