package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitAccessReasonTest extends AbstractOpenStringEnumTest<GitLabOrbitAccessReason> {

    GitLabOrbitAccessReasonTest() {
        super(
                GitLabOrbitAccessReason.class,
                GitLabOrbitAccessReason::of,
                GitLabOrbitAccessReason::value,
                "unknown-value",
                GitLabOrbitAccessReason.UNRECOGNIZED);
    }
}
