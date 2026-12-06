package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeTrainEnforcementTest extends AbstractOpenStringEnumTest<GitLabMergeTrainEnforcement> {

    GitLabMergeTrainEnforcementTest() {
        super(
                GitLabMergeTrainEnforcement.class,
                GitLabMergeTrainEnforcement::of,
                GitLabMergeTrainEnforcement::value,
                "unknown-value",
                GitLabMergeTrainEnforcement.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabMergeTrainEnforcement.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
