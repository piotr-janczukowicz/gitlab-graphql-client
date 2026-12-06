package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackagesProtectionRuleAccessLevelTest
        extends AbstractOpenStringEnumTest<GitLabPackagesProtectionRuleAccessLevel> {

    GitLabPackagesProtectionRuleAccessLevelTest() {
        super(
                GitLabPackagesProtectionRuleAccessLevel.class,
                GitLabPackagesProtectionRuleAccessLevel::of,
                GitLabPackagesProtectionRuleAccessLevel::value,
                "unknown-value",
                GitLabPackagesProtectionRuleAccessLevel.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabPackagesProtectionRuleAccessLevel.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
