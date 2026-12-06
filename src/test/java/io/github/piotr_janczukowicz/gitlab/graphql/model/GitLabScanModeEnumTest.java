package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabScanModeEnumTest extends AbstractClosedStringEnumTest<GitLabScanModeEnum> {

    GitLabScanModeEnumTest() {
        super(GitLabScanModeEnum.class, GitLabScanModeEnum::of, GitLabScanModeEnum::value, "unknown-value");
    }
}
