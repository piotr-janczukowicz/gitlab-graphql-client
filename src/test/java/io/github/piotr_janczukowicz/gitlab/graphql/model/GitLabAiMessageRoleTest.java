package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiMessageRoleTest extends AbstractOpenStringEnumTest<GitLabAiMessageRole> {

    GitLabAiMessageRoleTest() {
        super(
                GitLabAiMessageRole.class,
                GitLabAiMessageRole::of,
                GitLabAiMessageRole::value,
                "unknown-value",
                GitLabAiMessageRole.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabAiMessageRole.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
