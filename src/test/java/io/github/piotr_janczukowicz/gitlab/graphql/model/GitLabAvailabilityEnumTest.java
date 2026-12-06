package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAvailabilityEnumTest extends AbstractOpenStringEnumTest<GitLabAvailabilityEnum> {

    GitLabAvailabilityEnumTest() {
        super(
                GitLabAvailabilityEnum.class,
                GitLabAvailabilityEnum::of,
                GitLabAvailabilityEnum::value,
                "unknown-value",
                GitLabAvailabilityEnum.UNRECOGNIZED);
    }
}
