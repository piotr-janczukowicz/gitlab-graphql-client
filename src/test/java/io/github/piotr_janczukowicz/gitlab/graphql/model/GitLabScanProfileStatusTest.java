package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabScanProfileStatusTest extends AbstractOpenStringEnumTest<GitLabScanProfileStatus> {

    GitLabScanProfileStatusTest() {
        super(
                GitLabScanProfileStatus.class,
                GitLabScanProfileStatus::of,
                GitLabScanProfileStatus::value,
                "unknown-value",
                GitLabScanProfileStatus.UNRECOGNIZED);
    }
}
