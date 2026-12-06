package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastScannerProfileCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabDastScannerProfileCreateInputBuilder builder = GitLabDastScannerProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastScannerProfileCreateInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenProfileNameIsNull() {
        final GitLabDastScannerProfileCreateInputBuilder builder = GitLabDastScannerProfileCreateInputBuilder.builder(
                        ModelCatalogFixtures.dastScannerProfileCreateInput())
                .profileName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("profileName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastScannerProfileCreateInput input = GitLabDastScannerProfileCreateInputBuilder.builder()
                .fullPath("x")
                .profileName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"), entry("profileName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastScannerProfileCreateInput input = GitLabDastScannerProfileCreateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .profileName("x")
                .spiderTimeout(1)
                .targetTimeout(1)
                .scanType(GitLabDastScanTypeEnum.PASSIVE)
                .useAjaxSpider(true)
                .showDebugMessages(true)
                .tagList(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("profileName", "x"),
                        entry("spiderTimeout", 1),
                        entry("targetTimeout", 1),
                        entry("scanType", "PASSIVE"),
                        entry("useAjaxSpider", true),
                        entry("showDebugMessages", true),
                        entry("tagList", List.of("x")));
    }
}
