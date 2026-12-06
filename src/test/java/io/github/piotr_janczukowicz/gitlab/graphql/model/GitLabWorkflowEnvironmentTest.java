package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkflowEnvironmentTest extends AbstractOpenStringEnumTest<GitLabWorkflowEnvironment> {

    GitLabWorkflowEnvironmentTest() {
        super(
                GitLabWorkflowEnvironment.class,
                GitLabWorkflowEnvironment::of,
                GitLabWorkflowEnvironment::value,
                "unknown-value",
                GitLabWorkflowEnvironment.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabWorkflowEnvironment.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
