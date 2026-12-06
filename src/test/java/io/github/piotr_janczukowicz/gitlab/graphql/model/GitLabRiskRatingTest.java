package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabRiskRatingTest extends AbstractOpenStringEnumTest<GitLabRiskRating> {

    GitLabRiskRatingTest() {
        super(
                GitLabRiskRating.class,
                GitLabRiskRating::of,
                GitLabRiskRating::value,
                "unknown-value",
                GitLabRiskRating.UNRECOGNIZED);
    }
}
