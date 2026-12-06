package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabScanStatusTest extends AbstractOpenStringEnumTest<GitLabScanStatus> {

    GitLabScanStatusTest() {
        super(
                GitLabScanStatus.class,
                GitLabScanStatus::of,
                GitLabScanStatus::value,
                "unknown-value",
                GitLabScanStatus.UNRECOGNIZED);
    }
}
