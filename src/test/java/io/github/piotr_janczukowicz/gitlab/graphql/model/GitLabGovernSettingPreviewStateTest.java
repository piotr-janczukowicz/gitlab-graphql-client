package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGovernSettingPreviewStateTest extends AbstractOpenStringEnumTest<GitLabGovernSettingPreviewState> {

    GitLabGovernSettingPreviewStateTest() {
        super(
                GitLabGovernSettingPreviewState.class,
                GitLabGovernSettingPreviewState::of,
                GitLabGovernSettingPreviewState::value,
                "unknown-value",
                GitLabGovernSettingPreviewState.UNRECOGNIZED);
    }
}
