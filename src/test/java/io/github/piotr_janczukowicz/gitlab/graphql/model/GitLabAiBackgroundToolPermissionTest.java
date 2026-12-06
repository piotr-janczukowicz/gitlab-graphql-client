package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiBackgroundToolPermissionTest extends AbstractOpenStringEnumTest<GitLabAiBackgroundToolPermission> {

    GitLabAiBackgroundToolPermissionTest() {
        super(
                GitLabAiBackgroundToolPermission.class,
                GitLabAiBackgroundToolPermission::of,
                GitLabAiBackgroundToolPermission::value,
                "unknown-value",
                GitLabAiBackgroundToolPermission.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabAiBackgroundToolPermission.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
