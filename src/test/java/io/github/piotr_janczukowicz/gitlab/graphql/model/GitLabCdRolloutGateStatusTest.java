package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCdRolloutGateStatusTest extends AbstractClosedStringEnumTest<GitLabCdRolloutGateStatus> {

    GitLabCdRolloutGateStatusTest() {
        super(
                GitLabCdRolloutGateStatus.class,
                GitLabCdRolloutGateStatus::of,
                GitLabCdRolloutGateStatus::value,
                "unknown-value");
    }
}
