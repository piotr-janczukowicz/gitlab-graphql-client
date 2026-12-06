package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiDomainSettingActionTest extends AbstractClosedStringEnumTest<GitLabAiDomainSettingAction> {

    GitLabAiDomainSettingActionTest() {
        super(
                GitLabAiDomainSettingAction.class,
                GitLabAiDomainSettingAction::of,
                GitLabAiDomainSettingAction::value,
                "unknown-value");
    }
}
