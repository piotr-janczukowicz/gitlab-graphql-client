package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMilestoneStateEnumTest extends AbstractOpenStringEnumTest<GitLabMilestoneStateEnum> {

    GitLabMilestoneStateEnumTest() {
        super(
                GitLabMilestoneStateEnum.class,
                GitLabMilestoneStateEnum::of,
                GitLabMilestoneStateEnum::value,
                "unknown-value",
                GitLabMilestoneStateEnum.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabMilestoneStateEnum.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
