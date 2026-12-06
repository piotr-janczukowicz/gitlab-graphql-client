package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerProtectionTagRuleAccessLevelTest
        extends AbstractOpenStringEnumTest<GitLabContainerProtectionTagRuleAccessLevel> {

    GitLabContainerProtectionTagRuleAccessLevelTest() {
        super(
                GitLabContainerProtectionTagRuleAccessLevel.class,
                GitLabContainerProtectionTagRuleAccessLevel::of,
                GitLabContainerProtectionTagRuleAccessLevel::value,
                "unknown-value",
                GitLabContainerProtectionTagRuleAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabContainerProtectionTagRuleAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
