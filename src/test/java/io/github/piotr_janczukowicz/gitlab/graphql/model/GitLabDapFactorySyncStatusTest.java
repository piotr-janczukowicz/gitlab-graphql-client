package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDapFactorySyncStatusTest extends AbstractOpenStringEnumTest<GitLabDapFactorySyncStatus> {

    GitLabDapFactorySyncStatusTest() {
        super(
                GitLabDapFactorySyncStatus.class,
                GitLabDapFactorySyncStatus::of,
                GitLabDapFactorySyncStatus::value,
                "unknown-value",
                GitLabDapFactorySyncStatus.UNRECOGNIZED);
    }
}
