package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRepositoryVisibilityTest
        extends AbstractOpenStringEnumTest<GitLabArtifactCentralRepositoryVisibility> {

    GitLabArtifactCentralRepositoryVisibilityTest() {
        super(
                GitLabArtifactCentralRepositoryVisibility.class,
                GitLabArtifactCentralRepositoryVisibility::of,
                GitLabArtifactCentralRepositoryVisibility::value,
                "unknown-value",
                GitLabArtifactCentralRepositoryVisibility.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabArtifactCentralRepositoryVisibility.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
