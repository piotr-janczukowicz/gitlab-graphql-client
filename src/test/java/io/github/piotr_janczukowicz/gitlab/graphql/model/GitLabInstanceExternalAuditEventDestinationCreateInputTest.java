package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceExternalAuditEventDestinationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDestinationUrlIsNull() {
        final GitLabInstanceExternalAuditEventDestinationCreateInputBuilder builder =
                GitLabInstanceExternalAuditEventDestinationCreateInputBuilder.builder(
                                ModelCatalogFixtures.instanceExternalAuditEventDestinationCreateInput())
                        .destinationUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("destinationUrl");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabInstanceExternalAuditEventDestinationCreateInput input =
                GitLabInstanceExternalAuditEventDestinationCreateInputBuilder.builder()
                        .destinationUrl("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("destinationUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabInstanceExternalAuditEventDestinationCreateInput input =
                GitLabInstanceExternalAuditEventDestinationCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .destinationUrl("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("destinationUrl", "x"), entry("name", "x"));
    }
}
