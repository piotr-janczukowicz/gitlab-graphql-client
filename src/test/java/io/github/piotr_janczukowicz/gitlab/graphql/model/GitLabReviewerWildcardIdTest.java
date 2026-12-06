package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabReviewerWildcardIdTest extends AbstractClosedStringEnumTest<GitLabReviewerWildcardId> {

    GitLabReviewerWildcardIdTest() {
        super(
                GitLabReviewerWildcardId.class,
                GitLabReviewerWildcardId::of,
                GitLabReviewerWildcardId::value,
                "unknown-value");
    }
}
