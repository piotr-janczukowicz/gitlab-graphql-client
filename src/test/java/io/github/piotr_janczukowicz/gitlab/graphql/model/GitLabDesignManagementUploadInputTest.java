package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabDesignManagementUploadInputTest {

    private static GitLabDesignManagementUploadInputBuilder valid() {
        return GitLabDesignManagementUploadInputBuilder.builder(ModelCatalogFixtures.designManagementUploadInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("files", valid().files(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDesignManagementUploadInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDesignManagementUploadInput input = GitLabDesignManagementUploadInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .files(List.of(Upload.of("a.txt", "text/plain", new byte[] {1})))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("files", List.of(Upload.of("a.txt", "text/plain", new byte[] {1}))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDesignManagementUploadInput input = GitLabDesignManagementUploadInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .files(List.of(Upload.of("a.txt", "text/plain", new byte[] {1})))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("files", List.of(Upload.of("a.txt", "text/plain", new byte[] {1}))));
    }
}
