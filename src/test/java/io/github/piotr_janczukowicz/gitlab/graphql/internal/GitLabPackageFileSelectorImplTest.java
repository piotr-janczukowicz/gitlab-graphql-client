package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageFileSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"downloadPath\":\"x\"" + "," + "\"fileMd5\":\"x\""
                    + "," + "\"fileMetadata\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"fileName\":\"x\""
                    + "," + "\"fileSha1\":\"x\"" + "," + "\"fileSha256\":\"x\"" + "," + "\"id\":\"x\"" + ","
                    + "\"size\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageFileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.downloadPath());
        values.add(selector.fileMd5());
        values.add(selector.fileMetadata(GitLabPackageFileMetadataSelector::createdAt));
        values.add(selector.fileName());
        values.add(selector.fileSha1());
        values.add(selector.fileSha256());
        values.add(selector.id());
        values.add(selector.size());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageFileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPackageFileSelectorImpl::new, GitLabPackageFileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
