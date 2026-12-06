package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoCodeReviewLevelTest extends AbstractClosedStringEnumTest<GitLabDuoCodeReviewLevel> {

    GitLabDuoCodeReviewLevelTest() {
        super(
                GitLabDuoCodeReviewLevel.class,
                GitLabDuoCodeReviewLevel::of,
                GitLabDuoCodeReviewLevel::value,
                "unknown-value");
    }
}
