package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSharedRunnersSettingTest extends AbstractOpenStringEnumTest<GitLabSharedRunnersSetting> {

    GitLabSharedRunnersSettingTest() {
        super(
                GitLabSharedRunnersSetting.class,
                GitLabSharedRunnersSetting::of,
                GitLabSharedRunnersSetting::value,
                "unknown-value",
                GitLabSharedRunnersSetting.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabSharedRunnersSetting.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
