package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpSecurityBoundaryTest extends AbstractOpenStringEnumTest<GitLabAscpSecurityBoundary> {

    GitLabAscpSecurityBoundaryTest() {
        super(
                GitLabAscpSecurityBoundary.class,
                GitLabAscpSecurityBoundary::of,
                GitLabAscpSecurityBoundary::value,
                "unknown-value",
                GitLabAscpSecurityBoundary.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabAscpSecurityBoundary.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
