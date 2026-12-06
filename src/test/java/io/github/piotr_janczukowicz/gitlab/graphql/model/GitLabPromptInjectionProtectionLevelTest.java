package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPromptInjectionProtectionLevelTest
        extends AbstractOpenStringEnumTest<GitLabPromptInjectionProtectionLevel> {

    GitLabPromptInjectionProtectionLevelTest() {
        super(
                GitLabPromptInjectionProtectionLevel.class,
                GitLabPromptInjectionProtectionLevel::of,
                GitLabPromptInjectionProtectionLevel::value,
                "unknown-value",
                GitLabPromptInjectionProtectionLevel.UNRECOGNIZED);
    }
}
