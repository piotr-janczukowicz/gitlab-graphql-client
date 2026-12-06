package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmMetadataTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabHelmFileMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"channel\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"metadata\":{\"annotations\": \"text\"}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabHelmFileMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.channel());
        values.add(selector.createdAt());
        values.add(selector.metadata(GitLabPackageHelmMetadataTypeSelector::annotations));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabHelmFileMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabHelmFileMetadataSelectorImpl::new,
                GitLabHelmFileMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabJson.of("text"),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
