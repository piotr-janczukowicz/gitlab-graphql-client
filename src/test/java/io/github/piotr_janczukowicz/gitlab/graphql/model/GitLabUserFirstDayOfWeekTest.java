package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserFirstDayOfWeekTest extends AbstractOpenStringEnumTest<GitLabUserFirstDayOfWeek> {

    GitLabUserFirstDayOfWeekTest() {
        super(
                GitLabUserFirstDayOfWeek.class,
                GitLabUserFirstDayOfWeek::of,
                GitLabUserFirstDayOfWeek::value,
                "unknown-value",
                GitLabUserFirstDayOfWeek.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabUserFirstDayOfWeek.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
