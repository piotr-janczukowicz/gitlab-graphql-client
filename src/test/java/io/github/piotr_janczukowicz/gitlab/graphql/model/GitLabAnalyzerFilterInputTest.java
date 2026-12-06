package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyzerFilterInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAnalyzerTypeIsNull() {
        final GitLabAnalyzerFilterInputBuilder builder = GitLabAnalyzerFilterInputBuilder.builder(
                        ModelCatalogFixtures.analyzerFilterInput())
                .analyzerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("analyzerType");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabAnalyzerFilterInputBuilder builder = GitLabAnalyzerFilterInputBuilder.builder(
                        ModelCatalogFixtures.analyzerFilterInput())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAnalyzerFilterInput input = GitLabAnalyzerFilterInputBuilder.builder()
                .analyzerType(GitLabAnalyzerTypeEnum.SAST)
                .status(GitLabAnalyzerStatusEnum.SUCCESS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("analyzerType", "SAST"), entry("status", "SUCCESS"));
    }
}
